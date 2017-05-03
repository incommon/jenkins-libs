package edu.internet2.jenkins;

class DockerBuild implements Serializable {
  def steps
  def env
  def config
  DockerBuild(env, config){ 
    this.env = env
    this.config = config
  }
  
  def tag() {
    env.getEnvironment().toString()
  }
  
  def imagename() {
    readCommonBash('imagename')
  }
  
  def maintainer() {
    readCommonBash('maintainer')
  }
  
  def readCommonBash(String key = 'maintainer') {
    def matcher = config =~ (key + '="(.+)"')
    matcher ? matcher[0][1] : 'null'
  }
  
  def build(args){
    
  }
}