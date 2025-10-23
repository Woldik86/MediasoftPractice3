class Room {
    int roomNumber;
    int maxPeople;
    int pricePerNight;
    boolean isBooked;

    public Room(int roomNumber, int pricePerNight) {
        this.roomNumber = roomNumber;
        this.maxPeople = (int)(Math.random() * 4) + 1; // случайное число от 1 до 4
        this.pricePerNight = pricePerNight;
        this.isBooked = false;
    }

    public Room(int roomNumber, int maxPeople, int pricePerNight) {
        this.roomNumber = roomNumber;
        this.maxPeople = maxPeople;
        this.pricePerNight = pricePerNight;
        this.isBooked = false;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public int getMaxPeople() {
        return maxPeople;
    }

    public void setMaxPeople(int maxPeople) {
        this.maxPeople = maxPeople;
    }

    public int getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(int pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }
}


class EconomyRoom extends Room {
    public EconomyRoom(int roomNumber, int pricePerNight) {
        super(roomNumber, pricePerNight);
    }
}

abstract class ProRoom extends Room {
    public ProRoom(int roomNumber, int pricePerNight) {
        super(roomNumber, pricePerNight);
    }
}

class StandartRoom extends ProRoom {
    public StandartRoom(int roomNumber, int pricePerNight) {
        super(roomNumber, pricePerNight);
    }
}

class LuxRoom extends Room {
    public LuxRoom(int roomNumber, int pricePerNight) {
        super(roomNumber, pricePerNight);
    }
}

class UltraLuxRoom extends LuxRoom {
    public UltraLuxRoom(int roomNumber, int pricePerNight) {
        super(roomNumber, pricePerNight);
    }
}

interface RoomService<T extends Room> {
    void clean(T room);
    void reserve(T room);
    void free(T room);
}

class RoomAlreadyBookedException extends RuntimeException {
    public RoomAlreadyBookedException(String message) {
        super(message);
    }
}

class SimpleRoomService<T extends Room> implements RoomService<T> {


    @Override
    public void clean(T room) {
        System.out.println("Комната " + room.getRoomNumber() + " очищена");
    }

    @Override
    public void reserve(T room) {
        if (room.isBooked()) {
            // 8. Выбрасываем ошибку если комната уже забронирована
            throw new RoomAlreadyBookedException("Комната " + room.getRoomNumber() + " уже забронирована!");
        }
        room.setBooked(true);
        System.out.println("Комната " + room.getRoomNumber() + " забронирована");
    }

    @Override
    public void free(T room) {
        room.setBooked(false);
        System.out.println("Комната " + room.getRoomNumber() + " освобождена");
    }
}
public class Main {
    public static void main(String[] args) {
        EconomyRoom economyRoom = new EconomyRoom(101, 1000);
        StandartRoom standartRoom = new StandartRoom(201, 2000);
        UltraLuxRoom ultraLuxRoom = new UltraLuxRoom(301, 5000);

        SimpleRoomService<Room> roomService = new SimpleRoomService<>();

        System.out.println("=== Тестирование EconomyRoom ===");
        roomService.clean(economyRoom);
        roomService.reserve(economyRoom);
        System.out.println("Забронирована ли комната? " + economyRoom.isBooked());

        try {
            roomService.reserve(economyRoom);
        } catch (RoomAlreadyBookedException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        roomService.free(economyRoom);
        System.out.println("Забронирована ли комната после освобождения? " + economyRoom.isBooked());

        System.out.println("\n=== Тестирование StandartRoom ===");
        roomService.clean(standartRoom);
        roomService.reserve(standartRoom);
        roomService.free(standartRoom);

        System.out.println("\n=== Тестирование UltraLuxRoom ===");
        roomService.clean(ultraLuxRoom);
        roomService.reserve(ultraLuxRoom);
        roomService.free(ultraLuxRoom);

        SimpleRoomService<StandartRoom> standartService = new SimpleRoomService<>();
        SimpleRoomService<UltraLuxRoom> luxService = new SimpleRoomService<>();

        System.out.println("\n=== Тестирование специализированных сервисов ===");
        standartService.clean(standartRoom);
        luxService.clean(ultraLuxRoom);
    }
}