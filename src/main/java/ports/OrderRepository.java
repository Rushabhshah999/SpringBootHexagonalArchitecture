package ports;


import com.company.hexagon.domain.Order;

public interface OrderRepository {
    void save(Order order);
}