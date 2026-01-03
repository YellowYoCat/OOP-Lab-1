public class Person {
    private String prefix;
    private String name;
    private String suffix;
    private int age;
    private int YOUR_FINAL_AGE = 18;


    public Person(String prefix, String name, String suffix, int age){
        setPrefix(prefix);
        setName(name);
        setSuffix(suffix);
        setAge(age);
    }


    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty() ){
            throw new IllegalArgumentException( " Name cannot be null or empty you idiot");
        }
        this.name = name;
    }

    public String getSuffix() {
        return suffix;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    public int getAge() {
        return age;
    }

    public String setAge(int age) {
        this.age = age;
        if (age > YOUR_FINAL_AGE){
            return "your older than me, you old fart";
        }else if (age < YOUR_FINAL_AGE ){
            return "your younger than me, damn I'm getting old";
        } else {
            return "We are that same age";
        }
    }

    @Override
    public String toString() {
        return prefix + " " + name +  " " + suffix + " " + setAge(age);
    }
}
