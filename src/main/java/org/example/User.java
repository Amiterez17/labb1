package org.example;


public class User
{
    private String user_name;
    private String password;

    public User(String user_name, String password)
    {
        this.user_name=user_name;
        this.password=password;
    }

    public String getUser_name()
    {
        return this.user_name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String new_password)
    {
        this.password=new_password;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    @Override
    public String toString() {
        return "User{" +
                "user_name='" + user_name + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}

class InvalidInputException extends Exception
{
    public InvalidInputException(String message)
    {
        super(message);
    }
}