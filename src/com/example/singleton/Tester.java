package com.example.singleton;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;

public class Tester {

	public static void main(String[] args) throws Exception,CloneNotSupportedException {
		// TODO Auto-generated method stub
//		System.out.println("Hello World");

		// using lazy initialization
//		System.out.println(SingletonOne.getObject().hashCode());
//		System.out.println(SingletonOne.getObject().hashCode());

		// using eager initialization
//		System.out.println(SingletonTwo.getObject().hashCode());
//		System.out.println(SingletonTwo.getObject().hashCode());

//        System.out.println(SingletonThree.getObject().hashCode());	

		// break singleton using reflection API
		Constructor<SingletonThree> constructor = SingletonThree.class.getDeclaredConstructor();
		constructor.setAccessible(true);

		SingletonThree obj = constructor.newInstance();
//		System.out.println(obj.hashCode());
		
		// break singleton using serialization and de-serialization
		
		SingletonThree obj1 = SingletonThree.getObject();
		System.out.println(obj1.hashCode());
		
		ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("example.txt"));
		oos.writeObject(obj1);
		
		ObjectInputStream ois = new ObjectInputStream(new FileInputStream("example.txt"));
		SingletonThree obj2 = (SingletonThree) ois.readObject();
		System.out.println(obj2.hashCode());
		
		// break singleton using cloaning
//		SingletonThree obj3 = (SingletonThree) SingletonThree.clone()//;
		

	}

}
