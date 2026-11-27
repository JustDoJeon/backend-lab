package com.dodo.backendlab.product.exception;



public class ProductExistException extends RuntimeException{
    public ProductExistException() {
        super("이미 등록된 상품입니다.");
    }
}
