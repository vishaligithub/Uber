package filesystem;

import lombok.Data;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Data
public class Directory extends FileSystemNode{

    private final Map<String, FileSystemNode> children = new ConcurrentHashMap<>();


    public Directory(String name) {
        super(name);
    }

    @Override
    public boolean isFile() {
        return false;
    }

    public void addChild(String name, FileSystemNode node){
        if (children.containsKey(name))
            throw new RuntimeException("node already exists with this name "+name);
        node.setParent(this);
        children.put(name, node);
    }

    public FileSystemNode removeChild(String name){
        FileSystemNode remove = children.remove(name);
        if (remove!=null){
            remove.setParent(null);
        }
        return remove;
    }

    public Set<String> listNames(){
        return children.keySet();
    }

    public Collection<FileSystemNode> listNodes(){
        return children.values();
    }

    public boolean hasChild(String name){
        return children.containsKey(name);
    }

    public FileSystemNode getChild(String name){
        return children.get(name);
    }

}
