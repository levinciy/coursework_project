
package com.example.Course.controller;

import com.example.Course.dto.MultiStockMovementDto;
import com.example.Course.dto.StockMovementDto;
import com.example.Course.exception.InsufficientStockException;
import com.example.Course.model.MovementType;
import com.example.Course.service.ProductService;
import com.example.Course.service.StockMovementService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.*;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/movements")
public class StockMovementController {

    @Autowired
    private StockMovementService stockMovementService;

    @Autowired
    private ProductService productService;

    // === GET: Список движений ===
    @GetMapping
    public String showMovementsPage(Model model) {
        model.addAttribute("movements", stockMovementService.getAllMovements());
        return "movements/list";
    }

    // === GET: Форма добавления ===
   @GetMapping("/register")
    public String showAddMovementForm(Model model) {
        MultiStockMovementDto multi = new MultiStockMovementDto();
        // Сразу добавим одну строку для удобства
        multi.getMovementList().add(new StockMovementDto());
        model.addAttribute("multiMovementDto", multi);
        model.addAttribute("products", productService.getAllProducts());
        return "movements/register_multi";
    }

    @PostMapping("/register")
    public String addMovements(
            @ModelAttribute("multiMovementDto") MultiStockMovementDto multiDto,
            BindingResult result, Model model) {
        // Валидация — можно усложнить по желанию
        boolean hasErrors = false;
        for (StockMovementDto dto : multiDto.getMovementList()) {
            // отбрасываем пустые
            if (dto.getProductId() == null || dto.getQuantity() == null) continue;
            try {
                // используем механизмы валидации (можно вручную)
                // пример: stockValidator.validate(dto);
            } catch (Exception e) {
                hasErrors = true;
                model.addAttribute("error", "Ошибка в одной из строк: " + e.getMessage());
            }
        }
        if (hasErrors) {
            model.addAttribute("products", productService.getAllProducts());
            return "movements/register_multi";
        }
        List<StockMovementDto> validDtos = multiDto.getMovementList().stream()
        .filter(dto -> dto.getProductId() != null && dto.getQuantity() != null)
        .collect(Collectors.toList());

        stockMovementService.registerMultiple(validDtos);
        return "redirect:/movements";
    }

    // === GET: Форма редактирования ===
    @GetMapping("/edit/{id}")
    public String showEditMovementForm(@PathVariable("id") Long id, Model model) {
        StockMovementDto movementDto = stockMovementService.getMovementById(id);
        model.addAttribute("movementDto", movementDto);
        model.addAttribute("products", productService.getAllProducts());
        return "movements/edit";
    }

    // === POST: Удалить движение ===
    @PostMapping("/delete/{id}")
    public String deleteMovement(@PathVariable("id") Long id) {
        stockMovementService.deleteMovement(id);
        return "redirect:/movements";
    }
    
    @PostMapping("/update")
public String updateMovement(
        @Valid @ModelAttribute("movementDto") StockMovementDto movementDto,
        BindingResult result,
        Model model) {

    if (result.hasErrors()) {
        model.addAttribute("products", productService.getAllProducts());
        return "movements/register";
    }

    try {
        stockMovementService.updateMovement(movementDto);
    } catch (Exception e) {
        model.addAttribute("error", e.getMessage());
        model.addAttribute("products", productService.getAllProducts());
        return "movements/register";
    }

    return "redirect:/movements";
}

@ExceptionHandler(InsufficientStockException.class)
public String handleInsufficientStockException(Model model, Exception ex) {
    model.addAttribute("errorMessage", ex.getMessage());
    return "error";
}
}