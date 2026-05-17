package org.Testing.Trigger;

import java.io.IOException;

import org.Testing.TestScripts.TC1_Login;
import org.Testing.TestScripts.TC2_Create_Student;

public class Runner 
{
public static void main(String[] args) throws IOException 
{
TC1_Login obj1=new TC1_Login();
obj1.testCase1();

TC2_Create_Student obj2=new TC2_Create_Student();
obj2.testCase2();

}
}