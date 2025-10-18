package AST;

public class LibraryItem {
    public String name;
    public LibraryType type;

    public LibraryItem(String name, LibraryType type) {
        this.name = name;
        this.type = type;
    }

    public enum LibraryType {
        COMPONENT, INJECTABLE, COMMON_MODULE, INPUT, OUTPUT, EVENT_EMITTER, IDENTIFIER
    }

    @Override
    public String toString() {
        return name;
    }

}
