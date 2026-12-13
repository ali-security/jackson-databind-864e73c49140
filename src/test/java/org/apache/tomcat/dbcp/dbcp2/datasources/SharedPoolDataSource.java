package org.apache.tomcat.dbcp.dbcp2.datasources;

// Stand-in for 3rd party gadget type of [databind#2998] (not on test classpath):
// must be blocked before it gets instantiated
public class SharedPoolDataSource {
    public SharedPoolDataSource(String s) {
        throw new Error("Wrong!");
    }
}
