package com.arenim.project.translator.springboot.service.rc;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class SuccessReponse {
	public static <E> E newSuccessResponse(Class<E> clazz) {
		Method methodToFind;
		try {
			E instance = clazz.newInstance();
			methodToFind = clazz.getMethod("setRc", Integer.class);
			methodToFind.invoke(instance, 0);
			return instance;
		} catch (InstantiationException | IllegalAccessException | NoSuchMethodException | InvocationTargetException var3) {
			throw new RuntimeException(var3);
		}
	}


}