package filesystem;

import java.util.Set;

public class MainClass {

    public static void main(String[] args) {
        FileSystem fileSystem = new FileSystem();

        fileSystem.mkdir("/vishali/interview/SD/");
        fileSystem.mkdir("/vishali/interview/SD/LLD");
        fileSystem.mkdir("/vishali/interview/SD/HLD");



        Set<String> ls = fileSystem.ls("/vishali/interview/SD");
        System.out.println(ls);


        fileSystem.touch("/vishali/interview/SD/readme.md");
        System.out.println(fileSystem.ls("/vishali/interview/SD"));

        fileSystem.write("/vishali/interview/SD/readme.md","hello interview");
        System.out.println(fileSystem.read("/vishali/interview/SD/readme.md"));



        fileSystem.rename("/vishali/interview/SD/readme.md", "readme1.md");
        System.out.println(fileSystem.ls("/vishali/interview/SD"));

//        fileSystem.rm("/vishali/interview/SD/readme1.md");
//        System.out.println(fileSystem.ls("/vishali/interview/SD"));

        fileSystem.mkdir("/vishali/interview/SD/interviewPrep");
        System.out.println(fileSystem.ls("/vishali/interview/SD"));

        fileSystem.mv("/vishali/interview/SD/readme1.md", "/vishali/interview/SD/interviewPrep");
        System.out.println(fileSystem.ls("/vishali/interview/SD"));
        System.out.println(fileSystem.ls("/vishali/interview/SD/interviewPrep"));




    }
}
