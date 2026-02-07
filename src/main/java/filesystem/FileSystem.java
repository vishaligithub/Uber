package filesystem;

import java.util.HashSet;
import java.util.Set;

public class FileSystem {

    private final Directory root = new Directory("/");

    public void mkdir(String path){
        ensureDir(path);
    }

    public void touch(String filePath){
        String parentPath = getParentPath(filePath);
        String leafName = leafName(filePath);
        Directory parent = ensureDir(parentPath);
        if (parent.hasChild(leafName)){
            throw new RuntimeException("file already exists "+leafName);
        }

        File file = new File(leafName);
        parent.addChild(file.getName(), file);
    }

    public Set<String> ls(String path){
        FileSystemNode node = getNode(path);
        if (node == null)
            throw new RuntimeException("invalid path");
        if (node.isFile()) {
            Set<String> s = new HashSet<>();
            s.add(node.getName());
            return s;
        }
        return ((Directory)node).listNames();
    }

    public void write(String filePath, String content){
        FileSystemNode node = getNode(filePath);
        if (node == null)
            throw new RuntimeException("invalid path");
        if (!node.isFile())
            throw new RuntimeException("not a file");
        ((File)node).setContent(content);
    }

    public String read(String filePath){
        FileSystemNode node = getNode(filePath);
        if (node == null)
            throw new RuntimeException("invalid path");
        if (!node.isFile())
            throw new RuntimeException("not a file");
        return ((File)node).getContent();
    }

    public void rm(String filePath){
        FileSystemNode node = getNode(filePath);
        if (node == null)
            throw new RuntimeException("invalid path");
        if (node.getParent() == null)
            throw new RuntimeException("cannot delete root");
        Directory parent = node.getParent();
        parent.removeChild(node.getName());
        node.setParent(null);

    }

    public void  mv(String srcFilePath, String dstFilePath){
        FileSystemNode srcNode = getNode(srcFilePath);
        if (srcNode == null )
            throw new RuntimeException("cannot move");

        if (srcNode.getParent() == null)
            throw new RuntimeException("cannot move as parent is null");


        Directory destNode = (Directory)getNode(dstFilePath);
        if (destNode == null || destNode.isFile())
            throw new RuntimeException("invalid des");

        Directory curPar = srcNode.getParent();
        curPar.removeChild(srcNode.getName());
        destNode.addChild(srcNode.getName(), srcNode);

    }

    public void rename(String fileName, String renameTo){
        FileSystemNode srcNode = getNode(fileName);
        if (srcNode == null || srcNode.getParent() == null)
            throw new RuntimeException("cannot rename");
        Directory parent = srcNode.getParent();
        if (parent.hasChild(renameTo))
            throw new RuntimeException("already file exists with this name "+renameTo);
        parent.removeChild(srcNode.getName());
        srcNode.setName(renameTo);
        parent.addChild(renameTo, srcNode);

    }

    // ----------------helpers---------------

    public Directory ensureDir(String path){
        String p = normalize(path);
        if (p.equals("/"))
            return root;
        String[] paths = path.split("/");
        Directory curr = root;
        for (int i = 1; i< paths.length; i++){
            String part = paths[i];
            FileSystemNode child = curr.getChildren().get(part);
            if (child == null){
                Directory dir = new Directory(part);
                curr.addChild(part, dir);
                curr = dir;
            }else {
                if (child.isFile()) throw new RuntimeException("path contains file "+child);
                curr = (Directory) child;
            }
        }
        return curr;
    }

    public String normalize(String path){
        if (path == null || path.isBlank() || !path.startsWith("/"))
            throw new RuntimeException("invalid path");

        String s = path.trim().replaceAll("/+", "/");
        if (s.length()>1 && s.endsWith("/")) s =s.substring(0, s.length()-1);
        return s;
    }

    public String getParentPath(String path){
        String normalize = normalize(path);
        int i = normalize.lastIndexOf("/");
        if (i <= 0) return "/";
        return normalize.substring(0,i);
    }

    public String leafName(String path){
        String normalize = normalize(path);
        int i = normalize.lastIndexOf("/");
        return normalize.substring(i+1);
    }

    public FileSystemNode getNode(String path){
        String normalize = normalize(path);
        if (normalize.equals("/"))
            return root;

        FileSystemNode curr = root;
        String[] parts = path.split("/");
        for (int i =1; i< parts.length; i++){
            if (!(curr instanceof Directory))
                return null;
            Directory dir = (Directory) curr;
            FileSystemNode child = dir.getChild(parts[i]);
            if (child == null) return null;

            if (i == parts.length-1)
                return child;
            if (child.isFile()) return null;
            curr = child;
        }
        return curr;
    }
}
