package com.project.store.utils;

import com.project.store.dtos.ProductDto;
import com.project.store.dtos.RegisterUserRequest;
import com.project.store.dtos.UserDto;
import com.project.store.entities.Product;
import com.project.store.entities.User;

import java.math.BigDecimal;

public class Mapper {


    public static ProductDto mapProductToDto(Product product) {
        if ( product == null ) {
            return null;
        }

        Long id = product.getId();
        String name = product.getName();
        BigDecimal price = product.getPrice();
        String description = product.getDescription();
        Byte categoryId = product.getCategory().getId();

        return new ProductDto( id, name, price, description, categoryId );
    }

    public static UserDto mapUserToDTO(User user){
        if ( user == null ) {
            return null;
        }
        Long id = user.getId();
        String name = user.getName();
        String email = user.getEmail();
        return new UserDto( id, name, email );
    }

    public static User mapRegisterUserRequestToUser(RegisterUserRequest data){
        return User.builder()
                .name(data.getName())
                .email(data.getEmail())
                .password(data.getPassword())
                .build();
    }

}