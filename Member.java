public abstract class Member {
    private String id;
    private String name;

    //constructor
    public Member(String id, String name) {
        this.id = id;
        this.name = name;
    }

    //getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    
    public abstract int getMaxItems();
    public abstract int getLoanPeriod();
}
