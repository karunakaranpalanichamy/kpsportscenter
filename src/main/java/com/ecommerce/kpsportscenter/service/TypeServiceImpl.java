package com.ecommerce.kpsportscenter.service;

import com.ecommerce.kpsportscenter.entity.Type;
import com.ecommerce.kpsportscenter.model.TypeResponse;
import com.ecommerce.kpsportscenter.repository.TypeRepository;
import java.util.List;

/**
 *
 * @author Karuna
 */
public class TypeServiceImpl implements TypeService {

    private final TypeRepository typeRepository;

    public TypeServiceImpl(TypeRepository typeRepository) {
        this.typeRepository = typeRepository;
    }

    @Override
    public List<TypeResponse> getAllTypes() {
        List<Type> typeList = typeRepository.findAll();
        return typeList.stream().map(this::mapToTypeResponse).toList();
    }
    
    private TypeResponse mapToTypeResponse(Type type) {
        return TypeResponse.builder().id(type.getId()).name(type.getName()).build();
    }
}
