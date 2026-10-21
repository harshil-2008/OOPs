abstract class LibraryMedia {
    private String id;
    private String title;

    public LibraryMedia(String id, String title) {
        this.id = id;
        this.title = title;
    }

    public String getTitle() { return title; }
    public String getId() { return id; }

    abstract double computeLateFee(int daysLate);
}

class BookMedia extends LibraryMedia {
    public BookMedia(String id, String title) { super(id, title); }
    @Override
    double computeLateFee(int daysLate) { return daysLate * 5.0; }
}

class MagazineMedia extends LibraryMedia {
    public MagazineMedia(String id, String title) { super(id, title); }
    @Override
    double computeLateFee(int daysLate) { return daysLate * 3.0; }
}

class DVDMedia extends LibraryMedia {
    public DVDMedia(String id, String title) { super(id, title); }
    @Override
    double computeLateFee(int daysLate) { return daysLate * 15.0; }
}

class ReferenceBookMedia extends LibraryMedia {
    public ReferenceBookMedia(String id, String title) { super(id, title); }
    @Override
    double computeLateFee(int daysLate) { return 0.0; } // Reference items cannot be loaned
}

public class MediaLateFee {
    public static void main(String[] args) {
        LibraryMedia[] returnedBatch = {
            new BookMedia("B101", "Effective Java"),
            new DVDMedia("D201", "Data Structures Visualized"),
            new MagazineMedia("M301", "IEEE Software"),
            new ReferenceBookMedia("R401", "Encyclopedia of Computer Science")
        };

        int daysLate = 4;
        double totalFees = 0;

        System.out.println("Returned Media Batch Late Fee Audit (" + daysLate + " days late):");
        for (LibraryMedia media : returnedBatch) {
            double fee = media.computeLateFee(daysLate);
            totalFees += fee;
            System.out.printf("%-6s | %-32s | Late Fee: Rs. %6.2f%n", media.getId(), media.getTitle(), fee);
        }

        System.out.printf("\nTotal Batch Late Fees Collected: Rs. %.2f%n", totalFees);
    }
}
