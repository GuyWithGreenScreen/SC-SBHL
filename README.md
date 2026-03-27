# Super Cool Swing Build Helper Library (SC-SBHL)

## About

This library was created to greatly ease the amount of work needed to be done to generate large amounts of **Swing** components for projects.

## Features

> Builders

Builders are objects that give you a way to produce new fresh instances of a JComponent object, with the same properties.

This library provides the following builders:

- JButtonBuilder
- JTextAreaBuilder
- JTextFieldBuilder
- KeyBindingBuilder
- KeyListenBuilder
- GenericJComponentBuilder*

##### *This is a generic builder class which works for all JComponents. However it lacks the ability to customize non-generic properties.

> Handlers

Handlers help abstract creating structures which will usually take more code to create.

This libary provides the following handlers:

- FrameHandler
(This handler makes it more simple to create a JFrame)

- JComponentArrHandler
(This handler makes it very simple to create 1D or 2D object arrays)

> Helpers

Helpers are either supplementary classes for other classes, or simple functions to create certain objects.

This library provides the following helpers:

- JComponentHelper
(A deprecated class containing static methods to create JComponents)

- Vec2i
(A Vector2 Integer object)

## DISCLAIMER

This libary might not be a complete solution, please look through it to see if it's right for you.
