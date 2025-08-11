# TyGenerateDragonBlock

#### 介绍
基于Spigot1.12.2API，以DragonCore为主要依赖实现的自动生成且定义方块信息执行的插件
通过主线程执行，但保证了线程安全，且监听了区块的加载进行懒生成以达到最低性能消耗
