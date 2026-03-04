package jyton;


import org.python.util.PythonInterpreter;


public class Sample {
    public static void main(String[] args) {

        PythonInterpreter interpreter = new PythonInterpreter();
        PythonInterpreter interpreter2 = new PythonInterpreter();
        System.out.println("Java runs python code using jython");
     //   interpreter.execfile("DemoPythonFile.py");

        interpreter.execfile("testPython.py");
        interpreter2.execfile("DemoPythonFile.py");
        System.out.println("x: " + interpreter.get("x"));
        System.out.println("x: " + interpreter.get("y"));

      //  System.out.println(" print python: "+interpreter.toString());


    }
}