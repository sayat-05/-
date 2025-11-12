
public class MainComposite{
    public static void main(String[] args) {
        DirectoryComposite root = new DirectoryComposite("Root");
        FileLeaf file1 = new FileLeaf("File1.txt");
        FileLeaf file2 = new FileLeaf("File2.txt");

        DirectoryComposite subDir = new DirectoryComposite("SubDirectory");
        FileLeaf subFile1 = new FileLeaf("SubFile1.txt");

        root.add(file1);
        root.add(file2);
        subDir.add(subFile1);
        root.add(subDir);

        root.display(1);
    }
}
