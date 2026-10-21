// Set B
abstract class libraryResource
{
    private int ResourceID;
    private String Title;

    libraryResource(int id, String name)
    {
        ResourceID = id;
        Title = name;
    }

    public int getResourceID()
    {
        return ResourceID;
    }

    public String getTitle()
    {
        return Title;
    }

    abstract boolean issue();
    abstract void returnResource();
    abstract int lateFee(int days);

    public String toString()
    {
        return ("ID: " + ResourceID + ", Title: " + Title);
    }

    public boolean equals(Object obj)
    {
        libraryResource r = (libraryResource) obj;
        return ResourceID == r.ResourceID;
    }
}


class Book extends libraryResource
{
    boolean issued = false;

    Book(int ResourceID, String Title)
    {
        super(ResourceID, Title);
    }

    boolean issue()
    {
        if(issued == false)
        {
            issued = true;
            return true;
        }

        return false;
    }

    void returnResource()
    {
        issued = false;
    }

    int lateFee(int days)
    {
        return days * 5;
    }

    public String toString()
    {
        return super.toString() + ", Type: Book";
    }
}


class Magazine extends libraryResource
{
    boolean issued = false;

    Magazine(int ResourceID, String Title)
    {
        super(ResourceID, Title);
    }

    boolean issue()
    {
        if(issued == false)
        {
            issued = true;
            return true;
        }

        return false;
    }

    void returnResource()
    {
        issued = false;
    }

    int lateFee(int days)
    {
        return days * 3;
    }

    public String toString()
    {
        return super.toString() + ", Type: Magazine";
    }
}


class ReferenceBook extends libraryResource
{
    private String section;
    boolean issued = false;

    ReferenceBook(int ResourceID, String Title, String Section)
    {
        super(ResourceID, Title);
        this.section = Section;
    }

    boolean issue()
    {
        return false;
    }

    void returnResource()
    {
        System.out.println("Reference book can't be issued.");
    }

    int lateFee(int days)
    {
        return 0;
    }

    public String getSection()
    {
        return section;
    }

    public String toString()
    {
        return super.toString() + ", Type: Reference book";
    }
}


class DVD extends libraryResource
{
    boolean issued = false;

    DVD(int ResourceID, String Title)
    {
        super(ResourceID, Title);
    }

    boolean issue()
    {
        if(issued == false)
        {
            issued = true;
            return true;
        }

        return false;
    }

    void returnResource()
    {
        issued = false;
    }

    int lateFee(int days)
    {
        return days * 10;
    }

    public String toString()
    {
        return super.toString() + ", Type: DVD";
    }
}


public class SmartLibrary
{
    public static void main(String[] args)
    {
        libraryResource[] resources =
        {
            new Book(101, "Java Programming"),
            new Magazine(102, "Discrete Mathematics"),
            new ReferenceBook(103, "Computer Networks", "The OSI model"),
            new DVD(104, "Web Development")
        };


        System.out.println("Library Resources");

        for(libraryResource r : resources)
        {
            System.out.println(r);
        }


        System.out.println("\nBook Issue:");

        if(resources[0].issue())
            System.out.println("Book issued successfully");
        else
            System.out.println("Book cannot be issued");


        System.out.println("\nReference Book Issue:");

        if(resources[2].issue())
            System.out.println("Reference book issued successfully");
        else
            System.out.println("Reference book cannot be issued");


        System.out.println("\nLATE FEES");

        System.out.println("Book: Rs. " + resources[0].lateFee(4));
        System.out.println("Magazine: Rs. " + resources[1].lateFee(3));
        System.out.println("Reference Book: Rs. " + resources[2].lateFee(5));
        System.out.println("DVD: Rs. " + resources[3].lateFee(2));


        System.out.println("\nINSTANCEOF TEST");

        for(libraryResource r : resources)
        {
            if(r instanceof ReferenceBook)
            {
                ReferenceBook ref = (ReferenceBook) r;

                System.out.println("Reference Book Section: " + ref.getSection());
            }
        }


        Book book1 = new Book(101, "Java");
        Book book2 = new Book(101, "Java Programming");

        System.out.println("\nEQUALITY TEST");

        if(book1.equals(book2))
            System.out.println("Both resources are equal.");
        else
            System.out.println("Resources are not equal.");
    }
}