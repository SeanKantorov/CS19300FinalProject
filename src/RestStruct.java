public class RestStruct extends Struct {
    String note;
    public RestStruct(String name, String note) {
        super(name);
        this.note = note;
    }

    public String toString() {
        return "name: " + name + " note: " + note;
    }
}