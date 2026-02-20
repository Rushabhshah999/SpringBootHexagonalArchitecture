package ports;

public interface CreateOrderUseCase {
    String create(String product, int quantity);
}