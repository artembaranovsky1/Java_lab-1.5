import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

interface Searchable {
    void searchByDate(String date);
}

class Notebook implements Searchable {
    private String owner;
    private List<NoteByDate> notes;

    public Notebook(String owner) {
        this.owner = owner;
        this.notes = new ArrayList<>();
        System.out.println("[СИСТЕМА] Створено блокнот власника: " + owner);
    }

    class NoteByDate {
        private String date;
        private String eventDescription;

        public NoteByDate(String date, String eventDescription) {
            this.date = date;
            this.eventDescription = eventDescription;
        }

        public String getDate() { return date; }

        @Override
        public String toString() {
            return String.format("| %-12s | %-30s ", date, eventDescription);
        }
    }

    public void addNote(String date, String description) {
        NoteByDate newNote = new NoteByDate(date, description);
        notes.add(newNote);
        System.out.println("[СИСТЕМА] Додано новий запис на дату: " + date);
    }

    @Override
    public void searchByDate(String searchDate) {
        System.out.println("\n--- Результати пошуку для дати: " + searchDate + " ---");
        boolean found = false;
        for (NoteByDate note : notes) {
            if (note.getDate().equalsIgnoreCase(searchDate)) {
                System.out.println(note);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Записів на цю дату не знайдено.");
        }
        System.out.println("------------------------------------------");
    }

    public void displayAll() {
        System.out.println("\n=== Вміст блокнота (" + owner + ") ===");
        System.out.println("--------------------------------------------");
        System.out.println("| Дата         | Подія                        ");
        System.out.println("--------------------------------------------");
        for (NoteByDate note : notes) {
            System.out.println(note);
        }
        System.out.println("--------------------------------------------");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть ім'я власника блокнота: ");
        String name = scanner.nextLine();
        Notebook myNotebook = new Notebook(name);

        System.out.print("Скільки записів ви хочете додати? ");
        int count = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < count; i++) {
            System.out.println("\nЗапис #" + (i + 1));
            System.out.print("Введіть дату (напр. 01.05.2026): ");
            String date = scanner.nextLine();
            System.out.print("Введіть опис події: ");
            String desc = scanner.nextLine();

            myNotebook.addNote(date, desc);
        }

        myNotebook.displayAll();

        
        System.out.print("\nВведіть дату для пошуку подій: ");
        String searchDate = scanner.nextLine();
        myNotebook.searchByDate(searchDate);

        System.out.println("\n[СИСТЕМА] Програму завершено.");
        scanner.close();
    }
}