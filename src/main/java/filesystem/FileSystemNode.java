package filesystem;

import lombok.Data;

@Data
public abstract class FileSystemNode {

    private String name;
    private Directory parent;

    public FileSystemNode(String name){
        this.name = name;
    }

    public abstract boolean isFile();
}
