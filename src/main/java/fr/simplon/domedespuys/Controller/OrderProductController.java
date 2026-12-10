package fr.simplon.domedespuys.Controller;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.Entity.OrderProduct;
import fr.simplon.domedespuys.Repository.OrderProductRepository;
import fr.simplon.domedespuys.Service.Interfaces.IPurchaseProductService;
import fr.simplon.domedespuys.Views.OrderProductView;
import fr.simplon.domedespuys.dto.PageResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/order-products")
public class OrderProductController {

    private OrderProductRepository orderProductRepository;
    private IPurchaseProductService purchaseProductService;

    public OrderProductController(OrderProductRepository orderProductRepository, IPurchaseProductService purchaseProductService) {
        this.orderProductRepository = orderProductRepository;
        this.purchaseProductService = purchaseProductService;
    }

    @GetMapping
    @JsonView(OrderProductView.OrderProductListView.class)
    public PageResponse<OrderProduct> getAllOrderProducts(
            @PageableDefault(size = 20, sort = "id") Pageable pageable) {
        return PageResponse.of(purchaseProductService.getPage(pageable));
    }

    @GetMapping("/{id}")
    @JsonView(OrderProductView.OrderProductDetailView.class)
    public Optional<OrderProduct> getOrderProductById(@PathVariable Long id) {
        return orderProductRepository.findById(id);
    }
}