# Composite Design Pattern – File System Example

## What is the Composite Pattern?

The **Composite Pattern** is a **structural design pattern** that lets you compose objects into **tree-like structures** to represent **part-whole hierarchies**. It allows clients to treat **individual objects** (leaves) and **compositions of objects** (composites) **uniformly** through a common interface.

### Key Idea

> *"Treat a single object and a group of objects the same way."*

This is especially useful when your data naturally forms a tree — like a file system, an organization chart, or a UI component tree.

---

## When to Use

| Scenario | Example |
|---|---|
| You need to represent a tree structure | File system with files & folders |
| You want clients to ignore the difference between individual and composite objects | A drawing app where shapes and groups of shapes share the same interface |
| You need to add/remove children dynamically | Menu items with sub-menus |

---

## UML Class Diagram

```
        ┌─────────────────────────┐
        │  «interface»            │
        │  FileSystemComponent    │
        │─────────────────────────│
        │ + show(indent: String)  │
        └────────────┬────────────┘
                     │ implements
          ┌──────────┴──────────┐
          │                     │
   ┌──────┴──────┐     ┌───────┴───────┐
   │    File      │     │    Folder     │
   │  (Leaf)      │     │  (Composite)  │
   │──────────────│     │───────────────│
   │ - name       │     │ - name        │
   │──────────────│     │ - children    │
   │ + show()     │     │───────────────│
   └──────────────┘     │ + add()       │
                        │ + show()      │
                        └───────────────┘
```

---

## Project Structure

```
Composite Pattern/
├── FileSystemComponent.java   // Component interface
├── File.java                  // Leaf class
├── Folder.java                // Composite class
├── CompositeDemo.java         // Client / Driver
└── README.md                  // This file
```

---

## File Descriptions

### 1. `FileSystemComponent.java` — Component Interface

```java
interface FileSystemComponent {
    void show(String indent);
}
```

- This is the **common interface** shared by both leaves (`File`) and composites (`Folder`).
- It declares the `show(String indent)` method that every component must implement.
- The `indent` parameter is used to visually represent the depth in the tree.

---

### 2. `File.java` — Leaf

```java
public class File implements FileSystemComponent {

    private String name;

    public File(String name) {
        this.name = name;
    }

    @Override
    public void show(String indent) {
        System.out.println(indent + "- File: " + name);
    }
}
```

- Represents a **leaf node** in the tree — a file that cannot contain children.
- Implements `FileSystemComponent` and simply prints its own name with the given indentation.

---

### 3. `Folder.java` — Composite

```java
public class Folder implements FileSystemComponent {

    private String name;
    private List<FileSystemComponent> children = new ArrayList<>();

    public Folder(String name) { this.name = name; }

    public void add(FileSystemComponent component) {
        children.add(component);
    }

    @Override
    public void show(String indent) {
        System.out.println(indent + "+ Folder: " + name);
        for (FileSystemComponent component : children) {
            component.show(indent + "   ");
        }
    }
}
```

- Represents a **composite node** — a folder that can hold both files and other folders.
- Maintains a `List<FileSystemComponent>` to store its children.
- The `add()` method allows adding any `FileSystemComponent` (file **or** folder).
- The `show()` method prints the folder name and then **recursively** calls `show()` on every child, increasing the indentation to visualize depth.

---

### 4. `CompositeDemo.java` — Client / Driver

```java
public class CompositeDemo {

    public static void main(String[] args) {

        File fileA = new File("fileA.txt");
        File fileB = new File("fileB.txt");
        File fileC = new File("fileC.txt");
        File fileD = new File("fileD.txt");

        Folder folder1 = new Folder("Folder1");
        folder1.add(fileC);
        folder1.add(fileD);

        Folder root = new Folder("Root");
        root.add(fileA);
        root.add(fileB);
        root.add(folder1);

        root.show("");
    }
}
```

- Builds the following tree structure and displays it:

```
Root/
├── fileA.txt
├── fileB.txt
└── Folder1/
    ├── fileC.txt
    └── fileD.txt
```

---

## How to Compile and Run

```bash
# Compile all Java files
javac *.java

# Run the demo
java CompositeDemo
```

### Expected Output

```
+ Folder: Root
   - File: fileA.txt
   - File: fileB.txt
   + Folder: Folder1
      - File: fileC.txt
      - File: fileD.txt
```

---

## Advantages of the Composite Pattern

| Advantage | Description |
|---|---|
| **Uniformity** | Clients treat leaves and composites identically via the common interface |
| **Extensibility** | New component types can be added without modifying existing code |
| **Simplifies client code** | No need for type-checking (`instanceof`) to differentiate files from folders |
| **Recursive composition** | Naturally models tree structures of any depth |

## Disadvantages

| Disadvantage | Description |
|---|---|
| **Overly general** | The interface may expose methods (like `add`) that don't make sense for leaf nodes |
| **Harder to restrict** | Difficult to constrain the types of children a composite can hold at compile time |

---

## Real-World Analogies

- **File system**: Files (leaves) and folders (composites) both support operations like *display*, *delete*, and *get size*.
- **GUI frameworks**: A `Button` is a leaf; a `Panel` is a composite that contains other components.
- **Organization hierarchy**: An employee is a leaf; a department is a composite containing employees and sub-departments.
