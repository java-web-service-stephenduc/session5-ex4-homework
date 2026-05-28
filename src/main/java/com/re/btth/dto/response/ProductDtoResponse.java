package com.re.btth.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class ProductDtoResponse {
    private Long id;
    private String name;
    private String price;
    private int stock;
}
