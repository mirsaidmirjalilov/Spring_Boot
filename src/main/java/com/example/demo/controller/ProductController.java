package com.example.demo.controller;

import com.example.demo.dto.BaseResponse;
import com.example.demo.dto.ErrorDTO;
import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
import com.example.demo.service.ProductService;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@Tag(
        name = "Product API - ProductController",
        description = "API's for controlling the project"
)
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(
            summary = "endpoint for creating the product",
            description = "used to create the new Product"
    )
    @PostMapping("/create")
    public BaseResponse<ProductResponse> create(@RequestBody @Valid ProductRequest request){
        ProductResponse response = productService.create(request);
        return new BaseResponse<>(response);
    }

    @Operation(
            summary = "endpoint for finding all the products",
            description = "used to find all the Products"
    )
    @GetMapping("/findAll")
    public List<ProductResponse> findAll(){
        List<ProductResponse> all = productService.findAll();
        return new BaseResponse<>(all).getData();
    }

    @Operation(
            summary = "endpoint to find the product by id"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Product found"
                    ),
                    @ApiResponse(responseCode = "404", description = "Not Found", content = {
                            @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = ErrorDTO.class))
                    }),
                    @ApiResponse(
                            responseCode = "500",
                            description = "Server error"
                    )
            }
    )
    @GetMapping("/findById/{id}")
    public BaseResponse<ProductResponse> findById(@PathVariable("id") Integer id){
        ProductResponse byId = productService.findById(id);
        return new BaseResponse<>(byId);
    }

    @Hidden
    @DeleteMapping("/deleteById/{id}")
    public BaseResponse<String> deleteById(@PathVariable("id") Integer id){
        productService.deleteById(id);
        return new BaseResponse<>("deleted");
    }

    @Operation(
            summary = "endpoint to find the products between prices"
    )
    @GetMapping("/findProductsBetweenPrices")
    public BaseResponse<List<ProductResponse>> findProductsBetweenPrices(
            @Parameter(
                    name =  "minPrice",
                    description  = "Minimal price - biz qidirayotgan productning minimal price`si",
                    example = "100",
                    required = true)
            @RequestParam(name = "minPrice") Integer minPrice,
            @Parameter(
                    name =  "maxPrice",
                    description  = "Maximum price - biz qidirayotgan productning maximum price`si",
                    example = "100000",
                    required = true)
            @RequestParam(name = "maxPrice") Integer maxPrice
    ){
        List<ProductResponse> productsBetweenPrices = productService.findProductsBetweenPrices(minPrice, maxPrice);
        return new BaseResponse<>(productsBetweenPrices);
    }
}
