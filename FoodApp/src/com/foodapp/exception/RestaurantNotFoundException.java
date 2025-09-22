// com/foodapp/exception/RestaurantNotFoundException.java
package com.foodapp.exception;
public class RestaurantNotFoundException extends RuntimeException {
    public RestaurantNotFoundException(String msg) { super(msg); }
}