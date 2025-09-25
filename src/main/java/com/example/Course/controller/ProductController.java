
package com.example.Course.controller;

import com.example.Course.dto.ProductDto;
import com.example.Course.exception.DuplicateArticleException;
import com.example.Course.model.Product;
import com.example.Course.service.CategoryService;
import com.example.Course.service.ProductService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/products")
public class ProductController {

     @Autowired
    private ProductService productService;
     @Autowired
    private CategoryService categoryService;

    @GetMapping
    public String showProductsPage(Model model) {
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
        return "products/list"; 
    }
    
    @GetMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String showAddProductForm(Model model) {
        model.addAttribute("productDto", new ProductDto());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "products/add";
    }
    
    @PostMapping("/add")
@PreAuthorize("hasRole('ADMIN')")
public String addProduct(@Valid @ModelAttribute("productDto") ProductDto dto,
                        BindingResult result,
                        Model model) {
    if (result.hasErrors()) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "products/add"; 
    }
    productService.addProduct(dto);
    return "redirect:/products";
}
    
    @PostMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id) {
        productService.deleteProduct(id);
        return "redirect:/products";
    }
    
     @GetMapping("/edit/{id}")
@PreAuthorize("hasRole('ADMIN')")
public String showEditProductForm(@PathVariable Long id, Model model) {
    Product product = productService.getProductById(id);
    ProductDto dto = new ProductDto();
    dto.setId(product.getId());
    dto.setName(product.getName());
    dto.setArticle(product.getArticle());
    dto.setUnit(product.getUnit());
    dto.setMinStockLevel(product.getMinStockLevel());
    dto.setCategoryId(product.getCategory() != null ? product.getCategory().getId() : null);

    model.addAttribute("productDto", dto);
    model.addAttribute("categories", categoryService.getAllCategories()); 
    return "products/edit";
}


    @PostMapping("/update")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateProduct(
            @Valid @ModelAttribute("productDto") ProductDto productDto,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            return "products/edit";
        }

        try {
            productService.updateProduct(productDto.getId(), productDto);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "products/edit";
        }

        return "redirect:/products";
    }
    
    @ExceptionHandler(DuplicateArticleException.class)
public String handleInsufficientStockException(Model model, Exception ex) {
    model.addAttribute("errorMessage", ex.getMessage());
    return "error";
}
}
