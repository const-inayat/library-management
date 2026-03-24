package com.inayat.librarymanagement.specification;

import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class SpecificationBuilder<T> {
    private final List<Specification<T>> specs = new ArrayList<>();

    public SpecificationBuilder<T> addIfTrue(Boolean condition, Specification<T> spec){
        if(Boolean.TRUE.equals(condition)){
            specs.add(spec);
        }
        return this;
    }

    public <V> SpecificationBuilder<T> addIfNotNull(
            V value,
            Function<V, Specification<T>> mapper){
        if(value != null){
            specs.add(mapper.apply(value));
        }
        return this;
    }

    public Specification<T> build(){
        return specs.stream()
                .reduce(Specification::and)
                .orElse(null);
    }
}
