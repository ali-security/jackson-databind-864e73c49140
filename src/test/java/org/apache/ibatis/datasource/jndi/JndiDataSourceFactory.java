package org.apache.ibatis.datasource.jndi;

// Stand-in for 3rd party gadget type of [databind#1899] (not on test classpath):
// must be blocked before it gets instantiated
public class JndiDataSourceFactory {
    public JndiDataSourceFactory(String s) {
        throw new Error("Wrong!");
    }
}
