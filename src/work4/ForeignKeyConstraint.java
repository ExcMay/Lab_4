package work4;

/**
 * Описує обмеження зовнішнього ключа між двома таблицями(дочірньою і батьківською)
 */

public class ForeignKeyConstraint {
    public Table child, parent;
    public String childField, parentField;

    public ForeignKeyConstraint(Table child, String childField,
                                Table parent, String parentField) {
        this.child = child;
        this.childField = childField;
        this.parent = parent;
        this.parentField = parentField;
    }
}