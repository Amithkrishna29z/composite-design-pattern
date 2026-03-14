public class CompositeDemo {

    public static void main(String[] args) {
        
        File fileA = new File("fileA.txt");
        File fileB = new File("fileB.txt");
        File fileC = new File("fileC.txt");
        File fileD = new File("fileD.txt");

        Folder folder1= new Folder("Folder1");
        folder1.add(fileC);
        folder1.add(fileD);
        Folder root= new Folder("Root");
        root.add(fileA);
        root.add(fileB);
        root.add(folder1);

        root.show("");
    }
    
}
