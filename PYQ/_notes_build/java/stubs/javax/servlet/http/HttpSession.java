package javax.servlet.http; public interface HttpSession { void setAttribute(String n,Object v); Object getAttribute(String n); void invalidate(); String getId(); }
