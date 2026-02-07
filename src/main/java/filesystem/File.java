package filesystem;

import lombok.Data;

@Data
public class File extends FileSystemNode{

    private String content;

    public File(String name) {
        super(name);
    }

    @Override
    public boolean isFile() {
        return true;
    }
}
