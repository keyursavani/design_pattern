package com.example.singleton;

import java.io.Serializable;

public class SingletonThree  implements Serializable,Cloneable{
	private static final long serialVersionUID = 1L;
	
	private static SingletonThree obj;
	
	private SingletonThree() {
		if(obj != null) {
			throw new RuntimeException("Object is already available");
		}
	}


	public static SingletonThree getObject() {

		if (obj == null) {

			synchronized (SingletonThree.class) {
				if (obj == null) {

					obj = new SingletonThree();
				}
			}
		}
		return obj;
	}
	
	// for not break at serialization and de-serialization
	
	public Object readResolve() {
		return obj;
	}
	
	// for cloaning
	@Override
	public  Object clone() throws CloneNotSupportedException {
		return  obj;
//		return  super.clone();
	}

}
