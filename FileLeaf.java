public class FileLeaf extends FileSystemComponent {
    public FileLeaf(String name) {
        super(name);
    }

    @Override
    public void display(int depth) {
        System.out.println("-".repeat(depth) + " File: " + name);
    }
}