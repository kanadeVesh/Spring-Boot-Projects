package com.nt.factory;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.nt.dao.IEmployeeDAO;


@Component("daoFactory")
public class EmployeeDAOFactory implements FactoryBean<IEmployeeDAO> {
	@Value("${dao.id}")
	private   String  daoId;

	@Override
	public IEmployeeDAO getObject() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public @Nullable Class<?> getObjectType() {
		// TODO Auto-generated method stub
		return null;
	}

}
