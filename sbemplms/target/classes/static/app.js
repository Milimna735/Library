(function() {
  'use strict';

  angular.module('libraryApp', [])
    .controller('LibraryCtrl', ['$http', '$window', function($http, $window) {
      var vm = this;

      // State
      vm.books = [];
      vm.cart = [];
      vm.wishlist = [];
      vm.categories = [];
      vm.statuses = [];
      vm.searchText = '';
      vm.selectedCategory = '';
      vm.selectedStatus = '';
      vm.sortBy = 'title';
      vm.sidebarOpen = false;
      vm.wishlistOpen = false;
      vm.checkoutForm = { name: '', email: '', address: '', paymentMethod: '' };

      // Page title used in template
      vm.getPageTitle = function() {
        return 'Books';
      };

      // Sample fallback data used when the backend /api/books isn't available
      var sampleBooks = [
        { id: 1, title: 'The Hobbit', author: 'J.R.R. Tolkien', isbn: '978-0007525492', publisher: 'HarperCollins', categoryName: 'Fantasy', statusName: 'Available', pageCount: 310, price: 9.99 },
        { id: 2, title: '1984', author: 'George Orwell', isbn: '978-0451524935', publisher: 'Signet Classics', categoryName: 'Dystopian', statusName: 'Available', pageCount: 328, price: 7.99 },
        { id: 3, title: 'Clean Code', author: 'Robert C. Martin', isbn: '978-0132350884', publisher: 'Prentice Hall', categoryName: 'Programming', statusName: 'Available', pageCount: 464, price: 32.50 }
      ];

      // Helper to merge persisted local books (from localStorage) with server/sample list
      function mergePersisted(list) {
        try {
          var persisted = JSON.parse(localStorage.getItem('libraryLocalBooks') || '[]');
          if (Array.isArray(persisted) && persisted.length) {
            // ensure ids don't collide: shift ids if necessary
            var maxId = list.reduce(function(m,x){ return Math.max(m, x.id || 0); }, 0);
            persisted.forEach(function(p){ if (!p.id) p.id = ++maxId; });
            return list.concat(persisted);
          }
        } catch(e) { /* ignore */ }
        return list;
      }

      // Load books from API if available; otherwise populate sampleBooks so UI renders and actions work.
      function loadBooks() {
        if (!$http) {
          vm.books = mergePersisted(sampleBooks.slice());
          vm.categories = Array.from(new Set(vm.books.map(function(b){ return b.categoryName || ''; }))).filter(Boolean);
          vm.statuses = Array.from(new Set(vm.books.map(function(b){ return b.statusName || ''; }))).filter(Boolean);
          return;
        }

        $http.get('/api/book').then(function(resp) {
          vm.books = mergePersisted(resp.data || sampleBooks.slice());
          // derive simple categories/status lists
          vm.categories = Array.from(new Set(vm.books.map(function(b){ return b.categoryName || ''; }))).filter(Boolean);
          vm.statuses = Array.from(new Set(vm.books.map(function(b){ return b.statusName || ''; }))).filter(Boolean);
        }, function(err) {
          // If backend isn't reachable or returns 404, use the local sample dataset so UI remains functional
          console.warn('Failed to load /api/book, using sample dataset.', err && err.status);
          vm.books = mergePersisted(sampleBooks.slice());
          vm.categories = Array.from(new Set(vm.books.map(function(b){ return b.categoryName || ''; }))).filter(Boolean);
          vm.statuses = Array.from(new Set(vm.books.map(function(b){ return b.statusName || ''; }))).filter(Boolean);
        });
      }

      // Add a book (tries server POST, falls back to client-side add). Persists client additions to localStorage so they survive reloads.
      vm.addBook = function(newBook) {
        if (!newBook) return;
        // simple ID generation
        var nextId = (vm.books.reduce(function(m,x){ return Math.max(m, x.id || 0); }, 0) || 0) + 1;
        var bookToAdd = angular.extend({ id: nextId }, newBook);

        function persistLocally(book) {
          try {
            var stored = JSON.parse(localStorage.getItem('libraryLocalBooks') || '[]');
            stored.push(book);
            localStorage.setItem('libraryLocalBooks', JSON.stringify(stored));
          } catch(e) { /* ignore */ }
        }

        if ($http) {
      // Use PUT to match server-side create endpoint (BookController @PutMapping("api/book"))
      $http.put('/api/book', bookToAdd).then(function(resp) {
        var added = resp.data || bookToAdd;
        vm.books.push(added);
            persistLocally(added);
            vm.categories = Array.from(new Set(vm.books.map(function(b){ return b.categoryName || ''; }))).filter(Boolean);
            vm.statuses = Array.from(new Set(vm.books.map(function(b){ return b.statusName || ''; }))).filter(Boolean);
          }, function(err) {
            console.warn('PUT /api/book failed, adding locally', err && err.status);
            vm.books.push(bookToAdd);
            persistLocally(bookToAdd);
            vm.categories = Array.from(new Set(vm.books.map(function(b){ return b.categoryName || ''; }))).filter(Boolean);
            vm.statuses = Array.from(new Set(vm.books.map(function(b){ return b.statusName || ''; }))).filter(Boolean);
          });
        } else {
          vm.books.push(bookToAdd);
          persistLocally(bookToAdd);
          vm.categories = Array.from(new Set(vm.books.map(function(b){ return b.categoryName || ''; }))).filter(Boolean);
          vm.statuses = Array.from(new Set(vm.books.map(function(b){ return b.statusName || ''; }))).filter(Boolean);
        }
      };

      // Sorting / filtering helpers
      vm.getSortedBooks = function() {
        var list = vm.books.slice();
        // basic search
        if (vm.searchText) {
          var q = vm.searchText.toLowerCase();
          list = list.filter(function(b) {
            return (b.title||'').toLowerCase().indexOf(q) !== -1 || (b.author||'').toLowerCase().indexOf(q) !== -1 || (b.isbn||'').toLowerCase().indexOf(q) !== -1;
          });
        }
        if (vm.selectedCategory) list = list.filter(function(b){ return b.categoryName === vm.selectedCategory; });
        if (vm.selectedStatus) list = list.filter(function(b){ return b.statusName === vm.selectedStatus; });

        // sort
        var key = vm.sortBy || 'title';
        list.sort(function(a,b){
          var va = a[key] || '';
          var vb = b[key] || '';
          if (typeof va === 'string') va = va.toLowerCase();
          if (typeof vb === 'string') vb = vb.toLowerCase();
          if (va < vb) return -1; if (va > vb) return 1; return 0;
        });
        return list;
      };

      // Return top N books (basic: first N after sorting)
      vm.getTopBooks = function(limit) {
        var l = vm.getSortedBooks();
        return (limit ? l.slice(0, limit) : l);
      };

      // Return newest books (by id desc) limited
      vm.getNewestBooks = function(limit) {
        var l = vm.books.slice().sort(function(a,b){ return (b.id||0) - (a.id||0); });
        return (limit ? l.slice(0, limit) : l);
      };

      vm.getAvailabilityClass = function(statusName) {
        if (!statusName) return '';
        if (statusName.toLowerCase().indexOf('available') !== -1) return 'badge success';
        if (statusName.toLowerCase().indexOf('out') !== -1) return 'badge danger';
        return 'badge';
      };

      // Cart / wishlist functions
      vm.addToCart = function(book) {
        if (!book) return;
        console.log('vm.addToCart called for book id=', book.id, 'title=', book.title);
        if (vm.cart.find(function(i){ return i.id === book.id; })) {
          console.log('book already in cart:', book.id);
          return;
        }
        vm.cart.push(book);
        // persist cart so other pages (dashboard) see the update
        writeCartStorage(vm.cart);
        if (typeof window.updateCartCount === 'function') window.updateCartCount();
        if (typeof window.updateCartDisplay === 'function') window.updateCartDisplay();
      };

      vm.removeFromCart = function(id) {
        console.log('vm.removeFromCart called for id=', id);
        vm.cart = vm.cart.filter(function(i){ return i.id !== id; });
        writeCartStorage(vm.cart);
        if (typeof window.updateCartCount === 'function') window.updateCartCount();
        if (typeof window.updateCartDisplay === 'function') window.updateCartDisplay();
      };

      vm.getCartTotal = function() {
        return vm.cart.reduce(function(sum, i){ return sum + (parseFloat(i.price)||0); }, 0);
      };

      vm.toggleWishlist = function(book) {
        if (!book) return;
        var idx = vm.wishlist.findIndex(function(i){ return i.id === book.id; });
        if (idx === -1) vm.wishlist.push(book);
        else vm.wishlist.splice(idx, 1);
  // persist wishlist so other pages see updates
  writeWishlistStorage(vm.wishlist);
  if (typeof window.updateWishlistDisplay === 'function') window.updateWishlistDisplay();
      };

      vm.isInWishlist = function(book) {
        return vm.wishlist.some(function(i){ return i.id === book.id; });
      };

      vm.canPlaceOrder = function() {
        return vm.cart.length > 0 && vm.checkoutForm.name && vm.checkoutForm.email && vm.checkoutForm.address && vm.checkoutForm.paymentMethod;
      };

      vm.placeOrder = function() {
        if (!vm.canPlaceOrder()) {
          alert('Please complete checkout details and add items to cart.');
          return;
        }
        // simple client-side order demo
        alert('Order placed. Thank you!');
        console.log('vm.placeOrder: clearing cart, order details:', vm.checkoutForm, 'cart total:', vm.getCartTotal());
        vm.cart = [];
        // persist cleared cart
        writeCartStorage(vm.cart);
        // refresh UI and notify dashboard updates
        if (typeof window.updateCartCount === 'function') window.updateCartCount();
        if (typeof window.updateCartDisplay === 'function') window.updateCartDisplay();
        vm.checkoutForm = { name: '', email: '', address: '', paymentMethod: '' };
      };

      // Initialization
      // Cart/wishlist persistence helpers (shared with dashboard functions)
      function readCartStorage() {
        try { return JSON.parse(localStorage.getItem('libraryCart') || '[]'); } catch(e) { return []; }
      }
      function writeCartStorage(c) {
        try { localStorage.setItem('libraryCart', JSON.stringify(c)); } catch(e) {}
      }
      function readWishlistStorage() {
        try { return JSON.parse(localStorage.getItem('libraryWishlist') || '[]'); } catch(e) { return []; }
      }
      function writeWishlistStorage(w) {
        try { localStorage.setItem('libraryWishlist', JSON.stringify(w)); } catch(e) {}
      }

      // Ensure vm.cart/wishlist sync with the dashboard localStorage keys on init
      vm.cart = readCartStorage();
      vm.wishlist = readWishlistStorage();

      // Expose utility functions that the server-side dashboard can call to keep behavior consistent
      window.addToCartFromApp = function(id, title, author, price, categoryName, statusName) {
        // avoid duplicates
        console.log('window.addToCartFromApp invoked for id=', id, 'title=', title);
        if (!vm.cart.find(function(i){ return i.id === id; })) {
          var item = { id: id, title: title, author: author, price: price, categoryName: categoryName, statusName: statusName };
          vm.cart.push(item);
          writeCartStorage(vm.cart);
        }
        // call dashboard update if present
        if (typeof window.updateCartCount === 'function') window.updateCartCount();
        if (typeof window.updateCartDisplay === 'function') window.updateCartDisplay();
      };

      window.toggleWishlistFromApp = function(id, title, author, price, categoryName, statusName, description) {
        console.log('window.toggleWishlistFromApp invoked for id=', id, 'title=', title);
        var idx = vm.wishlist.findIndex(function(i){ return i.id === id; });
        if (idx === -1) {
          vm.wishlist.push({ id:id, title:title, author:author, price:price, categoryName:categoryName, statusName:statusName, description:description });
        } else {
          vm.wishlist.splice(idx,1);
        }
        writeWishlistStorage(vm.wishlist);
        if (typeof window.updateWishlistDisplay === 'function') window.updateWishlistDisplay();
      };

      // Also expose functions under the short names used by dashboard so their onclicks work and update shared storage
      window.addToCart = function(id, title, author, price, categoryName, statusName) { window.addToCartFromApp(id,title,author,price,categoryName,statusName); };
      window.toggleWishlist = function(id, title, author, price, categoryName, statusName, description) { window.toggleWishlistFromApp(id,title,author,price,categoryName,statusName,description); };

      // Now load books
      loadBooks();

      // expose to window for debugging if needed
      if ($window) $window.__libraryApp = { vm: vm };
    }]);

})();
