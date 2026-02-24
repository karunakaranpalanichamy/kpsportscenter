package com.ecommerce.kpsportscenter.service;

import com.ecommerce.kpsportscenter.entity.Brand;
import com.ecommerce.kpsportscenter.model.BrandResponse;
import com.ecommerce.kpsportscenter.repository.BrandRepository;
import java.util.List;
import java.util.stream.Collectors;
import lombok.extern.log4j.Log4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Karuna
 */
@Service
@Log4j
public class BrandServiceImpl implements BrandService {

    @Autowired
    private final BrandRepository brandRepository;

    public BrandServiceImpl(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    @Override
    public List<BrandResponse> getBrands() {
        log.info("Fetching all brands!!!");
        List<Brand> brandList = brandRepository.findAll();
        List<BrandResponse> brandResponseList = brandList.stream().map(this::mapBrandToBrandResponse).
                collect(Collectors.toList());
        return brandResponseList;
    }

    private BrandResponse mapBrandToBrandResponse(Brand brand) {
        return BrandResponse.builder()
                .id(brand.getId())
                .name(brand.getName())
                .build();
    }
}
