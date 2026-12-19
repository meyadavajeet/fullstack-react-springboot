package com.a3coder.a3store.service;

import com.a3coder.a3store.dto.ProductDto;

import java.util.List;

public interface IProductService {

    List<ProductDto> getProducts();
}
