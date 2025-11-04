
(function() {
  'use strict';
  
  angular.module('bookApp', [])
    .controller('BookListController', function() {
      var vm = this;
      vm.cart = [];
      vm.wishlist = [];
      vm.books = [];
      vm.getPageTitle = function() {
        return 'Book List';
      };
      // Add more logic as needed
    });
})();