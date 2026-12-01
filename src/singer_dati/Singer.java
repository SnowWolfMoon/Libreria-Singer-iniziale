package singer_dati;
/**
 * Crea una classe per un cantante.
 *
 * Ogni cantante possiede:
 *
 * Nome
 * Età
 * Genere
 * Opere distintive
 */

// Crea una classe per un cantante.
public class Singer {
    private String name;
    private String gender;
    private int age;
    private String song;

    // Crea un costruttore per la classe cantante.

    public Singer() {

    }

    public Singer(String name, String gender, int age, String song) {
        this.name = name;
        this.gender = gender;
        setAge(age);// Utilizza il metodo setter per impostare l'età, in modo da applicare la validazione.
        this.song = song;
    }

    // Crea i metodi getter e setter per ogni attributo della classe cantante.
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            System.out.println("L'età non può essere negativa.");
        } else if (age > 120) {
            System.out.println("L'età non può essere superiore a 120 anni.");
        } else {
            this.age = age;
        }
    }

    public String getSong() {
        return song;
    }

    public void setSong(String song) {
        this.song = song;
    }
}
