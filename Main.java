import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Adapter ===");
        ForeignPayment foreign = new ForeignPayment();
        Payment payment = new PaymentAdapter(foreign);
        payment.pay(1500);

        System.out.println("\n=== 2. Decorator ===");
        Notifier notifier = new EmailNotifier();
        notifier = new SmsDecorator(notifier);
        notifier = new TelegramDecorator(notifier);
        notifier.send("Ваш заказ оформлен");

        System.out.println("\n=== 3. Facade ===");
        OrderFacade order = new OrderFacade();
        order.createOrder();

        System.out.println("\n=== 4. Composite ===");
        FileItem report = new FileItem("report.pdf", 100);
        FileItem photo = new FileItem("photo.png", 200);
        Folder work = new Folder("Работа");
        work.add(report);
        Folder documents = new Folder("Документы");
        documents.add(work);
        documents.add(photo);
        System.out.println("Размер папки " + documents.getName() + ": " + documents.getSize());

        System.out.println("\n=== 5. Proxy ===");
        Image image = new ImageProxy("photo.png");
        System.out.println("Программа запущена");
        image.display();
        image.display();
    }
}

// ===== 1. Adapter =====
interface Payment {
    void pay(int amount);
}

class ForeignPayment {
    public void makePayment(double money) {
        System.out.println("Оплата сторонней библиотекой: " + money);
    }
}

class PaymentAdapter implements Payment {
    private ForeignPayment payment;

    public PaymentAdapter(ForeignPayment payment) {
        this.payment = payment;
    }

    @Override
    public void pay(int amount) {
        payment.makePayment(amount);
    }
}

// ===== 2. Decorator =====
interface Notifier {
    void send(String message);
}

class EmailNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

class SmsDecorator implements Notifier {
    private Notifier notifier;

    public SmsDecorator(Notifier notifier) {
        this.notifier = notifier;
    }

    @Override
    public void send(String message) {
        notifier.send(message);
        System.out.println("SMS: " + message);
    }
}

class TelegramDecorator implements Notifier {
    private Notifier notifier;

    public TelegramDecorator(Notifier notifier) {
        this.notifier = notifier;
    }

    @Override
    public void send(String message) {
        notifier.send(message);
        System.out.println("Telegram: " + message);
    }
}

// ===== 3. Facade =====
class Inventory {
    public void check() {
        System.out.println("Проверяем наличие товара");
    }
}

class PaymentService {
    public void pay() {
        System.out.println("Оплачиваем заказ");
    }
}

class OrderRepository {
    public void save() {
        System.out.println("Сохраняем заказ");
    }
}

class NotificationService {
    public void send() {
        System.out.println("Отправляем уведомление покупателю");
    }
}

class OrderFacade {
    private Inventory inventory = new Inventory();
    private PaymentService payment = new PaymentService();
    private OrderRepository repository = new OrderRepository();
    private NotificationService notification = new NotificationService();

    public void createOrder() {
        inventory.check();
        payment.pay();
        repository.save();
        notification.send();
    }
}

// ===== 4. Composite =====
interface FileSystemComponent {
    int getSize();
}

class FileItem implements FileSystemComponent {
    private String name;
    private int size;

    public FileItem(String name, int size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public int getSize() {
        return size;
    }

    public String getName() {
        return name;
    }
}

class Folder implements FileSystemComponent {
    private String name;
    private List<FileSystemComponent> children = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void add(FileSystemComponent component) {
        children.add(component);
    }

    @Override
    public int getSize() {
        int total = 0;
        for (FileSystemComponent c : children) {
            total += c.getSize();
        }
        return total;
    }

    public String getName() {
        return name;
    }
}

// ===== 5. Proxy =====
interface Image {
    void display();
}

class RealImage implements Image {
    private String filename;

    public RealImage(String filename) {
        this.filename = filename;
        load();
    }

    private void load() {
        System.out.println("Загружаем изображение: " + filename);
    }

    @Override
    public void display() {
        System.out.println("Показываем изображение: " + filename);
    }
}

class ImageProxy implements Image {
    private String filename;
    private RealImage image;

    public ImageProxy(String filename) {
        this.filename = filename;
    }

    @Override
    public void display() {
        if (image == null) {
            image = new RealImage(filename);
        }
        image.display();
    }
}
