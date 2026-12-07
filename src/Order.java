import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order{

    private int orderId;
    private List<OrderItem> items;
    private Status status = Status.PENDING;

    public Order(int orderId, List<OrderItem> items){
        this.orderId = orderId;
        this.items = new ArrayList<>(items);
    }

    public int getOrderId(){
        return orderId;
    }
    public List<OrderItem> getItems(){
        return Collections.unmodifiableList(items);
    }
    public Status getStatus(){
        return status;
    }

    public void setStatus(Status status){
        this.status = status;
    }

    public enum Status{
        PENDING,
        COMPLETED,
        CANCELLED
    }
}