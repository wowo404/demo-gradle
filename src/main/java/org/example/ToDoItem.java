package org.example;

import lombok.Data;

@Data
public class ToDoItem implements Comparable<ToDoItem> {
    private Long id;
    private String name;
    private boolean completed;

    @Override
    public int compareTo(ToDoItem o) {
        return this.id.compareTo(o.id);
    }
}
