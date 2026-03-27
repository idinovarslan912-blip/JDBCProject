package org.example;

import entity.Person;
import repository.PersonRepository;
import repository.repositoryimpl.PersonRepositoryImpl;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ){
        PersonRepository personRepository = new PersonRepositoryImpl();

        // 1. Таблица түзүү
        personRepository.createTablePersons();

        // 2. Адам кошуу
        personRepository.insertPerson(new Person("Asan", 25, "Male", "asan@mail.com"));
        personRepository.insertPerson(new Person("Uson", 30, "Male", "uson@mail.com"));

//        // 3. Баарын тизмелөө
//        System.out.println("Бардык адамдар: " + personRepository.findAllPersons());

//        personRepository.findAllPersons();

        System.out.println(personRepository.findPersonById(3L));

    }

}
