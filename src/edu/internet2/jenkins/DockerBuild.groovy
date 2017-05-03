package edu.internet2.jenkins;

class DockerBuild implements Serializable {
  def script
  def env
  def config
  DockerBuild(script, env, config){ 
    this.script = script
    this.env = env
    this.config = config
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
    def matcher = config =~ (key + '="(.+)"')
    matcher ? matcher[0][1] : null
  }
  
  def build(args){
    
  }
}