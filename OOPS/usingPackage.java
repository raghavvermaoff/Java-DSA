import myPackage.userDefinedPackages;

public class usingPackage {
    public static void main(String[] args) {
             
      // Initializing the String variable 
      // with a value 
      String name = "GeeksforGeeks";
      
      // Creating an instance of class MyClass in 
      // the package.
      userDefinedPackages obj = new userDefinedPackages();
      
      obj.getNames(name);
    }
    
}
