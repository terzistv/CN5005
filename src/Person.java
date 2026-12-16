public class Person {
    private int id;
    private String name;
    private int gender;
    public enum Gender {
        MALE,
        FEMALE,
        UNKNOWN
    }
    private Integer father_id;
    private Integer mother_id;
    private Integer spouse_id;

    public Person(int id, String name, int gender, Integer father_id, Integer mother_id, Integer spouse_id){
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.father_id = father_id;
        this.mother_id = mother_id;
        this.spouse_id = spouse_id;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getGender() {
        return gender;
    }

    public Integer getFatherId() {
        return father_id;
    }

    public Integer getMotherId() {
        return mother_id;
    }

    public Integer getSpouseId() {
        return spouse_id;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGender(int gender) {
        this.gender = gender;
    }

    public void setFatherId(Integer father_id) {
        this.father_id = father_id;
    }

    public void setMotherId(Integer mother_id) {
        this.mother_id = mother_id;
    }

    public void setSpouseId(Integer spouse_id) {
        this.spouse_id = spouse_id;
    }

    public boolean isFather(Integer person_id) {
        return person_id == this.father_id;
    }

    public boolean isFather(Person person) {
        return person.getId() == this.father_id;
    }

    public boolean isMother(Integer person_id) {
        return person_id == this.mother_id;
    }

    public boolean isMother(Person person) {
        return person.getId() == this.mother_id;
    }

    public boolean isParent(Integer person_id) {
        return isFather(person_id) || isMother(person_id);
    }

    public boolean isParent(Person person) {
        return isFather(person) || isMother(person);
    }

    public boolean isSpouse(Integer person_id) {
        return person_id == this.spouse_id;
    }

    public boolean isSpouse(Person person) {
        return person.getId() == this.spouse_id;
    }

    public boolean isSibling(Person person) {
        return (father_id != null && mother_id != null) &&
            ((father_id == null && isMother(person.getMotherId)) ||
            (mother_id == null && isFather(person.getFatherId)));
    }

    public boolean isHalfSibling(Person person) {
        return (father_id != null && mother_id != null) &&
            ((person.isParent(father_id) && !person.isParent(mother_id)) ||
            (person.isParent(mother_id) && !person.isParent(father_id)));
    }

    public boolean isParentInLaw(Person person){
        return (father_id != null && person.isSpouse(father_id) && isParent(person)) ||
            (mother_id != null && person.isSpouse(mother_id) && isParent(person));
    }
}