
package com.ecommerce.kpsportscenter.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author Karuna
 */
@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class BrandResponse {

    private Integer id;
    private String name;
}
