# Java Object Cloning Examples

This folder contains examples demonstrating shallow copy and deep copy implementations in Java using the `Cloneable` interface.

## Overview

Object cloning in Java can be performed in two ways:
1. Shallow Copy
2. Deep Copy

The examples in this folder demonstrate both approaches using different class structures.

## Shallow Copy Example

### Classes Used
- `Person`: A class containing a name (String) and an Address object
- `Address`: A simple class containing a city name

In shallow copy, when an object is cloned:
- A new object is created
- The primitive fields are copied as is
- The references to objects point to the same memory location as the original object

### Key Points
```java
Person p1 = new Person("Pankaj", addr);
Person p2 = (Person) p1.clone();
```
When p2's address is modified, it affects p1's address because they share the same Address object reference.

## Deep Copy Example

### Classes Used
- `Users`: A class containing a username (String) and a Contacts object
- `Contacts`: A class containing email and phone (both String)

In deep copy, when an object is cloned:
- A new object is created
- The primitive fields are copied as is
- New copies of the referenced objects are created

### Key Implementation
```java
@Override
protected Object clone() throws CloneNotSupportedException {
    Users clonedUser = (Users) super.clone();
    clonedUser.contacts = (Contacts) contacts.clone();
    return clonedUser;
}
```

### Key Points
- The `clone()` method is overridden to create a deep copy
- Each referenced object is also cloned to create a completely independent copy
- Modifications to cloned object's references don't affect the original object

## How to Run

1. **Shallow Copy Example**:
   ```bash
   java CloningExample.ShallowCopy
   ```

2. **Deep Copy Example**:
   ```bash
   java CloningExample.DeepCopy
   ```

## Expected Behavior

### Shallow Copy
- When you modify the address in the cloned Person object, it affects the original object
- Both objects share the same Address reference

### Deep Copy
- When you modify the contacts in the cloned Users object, it doesn't affect the original object
- Each object has its own independent copy of the Contacts object

## Implementation Details

1. All classes that need to be cloned implement the `Cloneable` interface
2. The `clone()` method is overridden to provide the desired copying behavior
3. Deep copy implementation requires manual cloning of nested objects
4. Shallow copy relies on the default `Object.clone()` behavior
