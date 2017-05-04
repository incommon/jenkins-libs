package edu.internet2.jenkins;

class DockerBuild implements Serializable {
  def script
  def env
  def properties
  DockerBuild(script, env, properties){ 
    this.script = script
    this.env = env
    this.properties = properties
  }
  
  def envDebug() {
    script.echo "this works"
    env.getEnvironment().toString()
  }
  
  def tag() {
    if(env.BRANCH_NAME == "master"){
      "latest"
    }else{
      env.BRANCH_NAME
    }
  }
  
  def fullImageName() {
    
  }
  
  def imagename() {
    readCommonBash('imagename')
  }
  
  def maintainer() {
    def m = readCommonBash('maintainer')
    if(m == null){
      throw new RuntimeException("Maintainer must be defined in common.bash")
    }else{
      m
    }
    
  }
  
  def readCommonBash(String key = 'maintainer') {
    properties.get(key).replaceAll("^\"|\"$", "")
  }
  
  def build(args){
    
  }
}