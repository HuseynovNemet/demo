package com.jetacademy.demo.specification;

import com.jetacademy.demo.dao.entity.StudentEntity;
import org.springframework.data.jpa.domain.Specification;

public class StudentSpecification {

    public static Specification<StudentEntity> hasName(String name){
        return ((root, query, cb) ->
                name == null ? cb.conjunction() : cb.like(root.get("name"),"%"+ name +"%" ));
    }

    public static Specification<StudentEntity> hasSurname(String surname){
        return ((root, query, cb) ->
                surname == null ? cb.conjunction() : cb.like(root.get("surname"),"%"+ surname +"%" ));
    }

    public static Specification<StudentEntity> hasAge(Integer age){
        return ((root, query, cb) ->
                age == null ? cb.conjunction() : cb.equal(root.get("age"),age));
    }
}
