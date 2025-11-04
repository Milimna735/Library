package com.gabriel.emplms.repository;
import com.gabriel.emplms.entity.MemberData;
import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface MemberDataRepository extends CrudRepository<MemberData,Integer> {
    List<MemberData> findByFirstName(String firstName);
    List<MemberData> findByLastName(String lastName);
    List<MemberData> findByEmail(String email);
}